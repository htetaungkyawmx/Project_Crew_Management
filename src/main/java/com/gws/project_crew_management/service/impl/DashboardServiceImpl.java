package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.response.DashboardResponse;
import com.gws.project_crew_management.entity.Certificate;
import com.gws.project_crew_management.entity.Contract;
import com.gws.project_crew_management.entity.Crew;
import com.gws.project_crew_management.entity.Vessel;
import com.gws.project_crew_management.enums.ContractStatus;
import com.gws.project_crew_management.repository.*;
import com.gws.project_crew_management.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final CrewRepository crewRepository;
    private final CertificateRepository certificateRepository;
    private final ContractRepository contractRepository;
    private final VesselRepository vesselRepository;
    private final AccidentRepository accidentRepository;
    private final InjuryRepository injuryRepository;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Override
    public DashboardResponse getDashboardStats() {
        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysLater = today.plusDays(30);

        long totalCrew = crewRepository.count();
        long activeCrew = crewRepository.countByIsActive(true);
        long signOn = activeCrew;
        long signOff = totalCrew - activeCrew;

        long totalCertificates = certificateRepository.count();
        long expiredCertificates = certificateRepository.countByExpiryDateBefore(today);
        long expiringSoon = certificateRepository.countByExpiryDateBetween(today, thirtyDaysLater);

        long totalContracts = contractRepository.count();
        long activeContracts = contractRepository.countByStatus(ContractStatus.ACTIVE.name());
        long contractsExpiringSoon = contractRepository.countByEndDateBetween(today, thirtyDaysLater);

        long totalVessels = vesselRepository.count();
        long activeVessels = vesselRepository.countByIsActive(true);
        long inactiveVessels = totalVessels - activeVessels;

        DashboardResponse.DashboardStats stats = DashboardResponse.DashboardStats.builder()
                .totalCrew(totalCrew)
                .signOn(signOn)
                .signOff(signOff)
                .activeCrew(activeCrew)
                .expiredCertificates(expiredCertificates)
                .expiringSoon(expiringSoon)
                .activeContracts(activeContracts)
                .contractsExpiringSoon(contractsExpiringSoon)
                .totalCertificates(totalCertificates)
                .totalContracts(totalContracts)
                .totalPPT(expiredCertificates + expiringSoon)
                .totalVessels(totalVessels)
                .activeVessels(activeVessels)
                .inactiveVessels(inactiveVessels)
                .totalPieChart(totalCrew)
                .build();

        return DashboardResponse.builder()
                .stats(stats)
                .certificateExpiry(getCertificateExpiryList())
                .contractExpiry(getContractExpiryList())
                .recentActivities(getRecentActivitiesList())
                .upcomingEvents(getUpcomingEventsList())
                .overdueCrews(getOverdueCrewsList())
                .educationExpiry(getEducationExpiryList())
                .pieChart(getPieChartData())
                .build();
    }

    @Override
    public DashboardResponse.CertificateExpiry getExpiringCertificates() {
        return null;
    }

    @Override
    public DashboardResponse.ContractExpiry getExpiringContracts() {
        return null;
    }

    @Override
    public DashboardResponse.RecentActivity getRecentActivities() {
        return null;
    }

    private List<DashboardResponse.CertificateExpiry> getCertificateExpiryList() {
        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysLater = today.plusDays(30);

        var page = certificateRepository.findByExpiryDateBetween(
                today.minusDays(1), thirtyDaysLater, PageRequest.of(0, 10));

        return page.getContent().stream()
                .map(this::mapToCertificateExpiry)
                .collect(Collectors.toList());
    }

    private DashboardResponse.CertificateExpiry mapToCertificateExpiry(Certificate cert) {
        LocalDate today = LocalDate.now();
        long daysRemaining = ChronoUnit.DAYS.between(today, cert.getExpiryDate());
        String status = daysRemaining < 0 ? "Expired" :
                daysRemaining <= 30 ? "Expiring Soon" : "Valid";

        return DashboardResponse.CertificateExpiry.builder()
                .certificateName(cert.getCertificateName())
                .crewName(cert.getCrew() != null ? cert.getCrew().getFullName() : "N/A")
                .expiryDate(cert.getExpiryDate().toString())
                .daysRemaining(daysRemaining)
                .status(status)
                .build();
    }

    private List<DashboardResponse.ContractExpiry> getContractExpiryList() {
        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysLater = today.plusDays(30);

        var page = contractRepository.findByEndDateBetween(
                today, thirtyDaysLater, PageRequest.of(0, 10));

        return page.getContent().stream()
                .map(this::mapToContractExpiry)
                .collect(Collectors.toList());
    }

    private DashboardResponse.ContractExpiry mapToContractExpiry(Contract contract) {
        LocalDate today = LocalDate.now();
        long daysRemaining = ChronoUnit.DAYS.between(today, contract.getEndDate());
        String status = daysRemaining < 0 ? "Expired" :
                daysRemaining <= 30 ? "Expiring Soon" : "Active";

        return DashboardResponse.ContractExpiry.builder()
                .contractNumber(contract.getContractNumber())
                .vesselName(contract.getVessel() != null ? contract.getVessel().getVesselName() : "N/A")
                .crewName(contract.getCrew() != null ? contract.getCrew().getFullName() : "N/A")
                .expiryDate(contract.getEndDate().toString())
                .daysRemaining(daysRemaining)
                .status(status)
                .build();
    }

    private List<DashboardResponse.OverdueCrew> getOverdueCrewsList() {
        List<DashboardResponse.OverdueCrew> overdueCrews = new ArrayList<>();

        LocalDate today = LocalDate.now();
        List<Contract> expiringContracts = contractRepository.findByEndDateBetween(
                today.minusDays(365), today.plusDays(30), PageRequest.of(0, 50)).getContent();

        for (Contract contract : expiringContracts) {
            long daysRemaining = ChronoUnit.DAYS.between(today, contract.getEndDate());
            String status = daysRemaining < 0 ? "Overdue" : "Expiring Soon";

            overdueCrews.add(DashboardResponse.OverdueCrew.builder()
                    .crewName(contract.getCrew() != null ? contract.getCrew().getFullName() : "N/A")
                    .vesselName(contract.getVessel() != null ? contract.getVessel().getVesselName() : "N/A")
                    .rank(contract.getCrew() != null ? contract.getCrew().getCrewRank() : "N/A")
                    .overdueDays(Math.abs(daysRemaining))
                    .status(status)
                    .build());
        }

        return overdueCrews.stream().limit(7).collect(Collectors.toList());
    }

    private List<DashboardResponse.EducationExpiry> getEducationExpiryList() {
        List<DashboardResponse.EducationExpiry> educationList = new ArrayList<>();
        List<Object[]> qualificationData = getQualificationData();
        for (Object[] row : qualificationData) {
            String crewName = (String) row[0];
            String vesselName = (String) row[1];
            String rank = (String) row[2];
            String educationName = (String) row[3];
            String expireDate = row[4] != null ? row[4].toString() : "N/A";
            String capacity = (String) row[5];
            String remainingDays = (String) row[6];

            educationList.add(DashboardResponse.EducationExpiry.builder()
                    .crewName(crewName)
                    .vesselName(vesselName)
                    .rank(rank)
                    .educationName(educationName)
                    .expireDate(expireDate)
                    .capacity(capacity)
                    .remainingDays(remainingDays)
                    .build());
        }

        return educationList.stream().limit(5).collect(Collectors.toList());
    }

    private List<Object[]> getQualificationData() {
        return new ArrayList<>();
    }

    private List<DashboardResponse.RecentActivity> getRecentActivitiesList() {
        List<DashboardResponse.RecentActivity> activities = new ArrayList<>();

        List<Object[]> recentCrews = crewRepository.findRecentCrews();
        for (Object[] row : recentCrews) {
            String fullName = (String) row[0];
            String timestamp = formatTimestamp(row[1]);
            activities.add(DashboardResponse.RecentActivity.builder()
                    .activity("New crew added: " + fullName)
                    .timestamp(timestamp)
                    .user("System")
                    .type("CREW")
                    .build());
        }

        List<Object[]> recentCerts = certificateRepository.findRecentCertificates();
        for (Object[] row : recentCerts) {
            String certName = (String) row[0];
            String timestamp = formatTimestamp(row[1]);
            activities.add(DashboardResponse.RecentActivity.builder()
                    .activity("New certificate: " + certName)
                    .timestamp(timestamp)
                    .user("System")
                    .type("CERTIFICATE")
                    .build());
        }

        List<Object[]> recentContracts = contractRepository.findRecentContracts();
        for (Object[] row : recentContracts) {
            String contractNumber = (String) row[0];
            String timestamp = formatTimestamp(row[1]);
            activities.add(DashboardResponse.RecentActivity.builder()
                    .activity("New contract: " + contractNumber)
                    .timestamp(timestamp)
                    .user("System")
                    .type("CONTRACT")
                    .build());
        }

        activities.sort((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()));
        return activities.stream().limit(10).collect(Collectors.toList());
    }

    private String formatTimestamp(Object timestampObj) {
        if (timestampObj == null) return "N/A";
        if (timestampObj instanceof LocalDateTime) {
            return ((LocalDateTime) timestampObj).format(DATE_FORMATTER);
        }
        if (timestampObj instanceof LocalDate) {
            return ((LocalDate) timestampObj).toString();
        }
        return timestampObj.toString();
    }

    private List<DashboardResponse.UpcomingEvent> getUpcomingEventsList() {
        List<Object[]> upcomingEvents = contractRepository.findUpcomingEvents(
                LocalDate.now(), LocalDate.now().plusDays(30));

        List<DashboardResponse.UpcomingEvent> events = new ArrayList<>();
        for (Object[] row : upcomingEvents) {
            String eventDate = row[0] != null ? row[0].toString() : "N/A";
            String title = (String) row[1];
            String description = (String) row[2];
            String eventType = (String) row[3];

            events.add(DashboardResponse.UpcomingEvent.builder()
                    .title(title != null ? title : "Untitled Event")
                    .date(eventDate)
                    .type(eventType != null ? eventType : "General")
                    .description(description != null ? description : "")
                    .build());
        }

        return events;
    }

    private DashboardResponse.PieChartData getPieChartData() {
        long totalCrew = crewRepository.count();
        long activeCrew = crewRepository.countByIsActive(true);
        long inactiveCrew = totalCrew - activeCrew;

        List<DashboardResponse.PieChartSegment> segments = new ArrayList<>();
        segments.add(DashboardResponse.PieChartSegment.builder()
                .label("Sign On")
                .value(activeCrew)
                .color("#4CAF50")
                .build());
        segments.add(DashboardResponse.PieChartSegment.builder()
                .label("Sign Off")
                .value(inactiveCrew)
                .color("#F44336")
                .build());

        return DashboardResponse.PieChartData.builder()
                .totalCrew(totalCrew)
                .signOn(activeCrew)
                .signOff(inactiveCrew)
                .segments(segments)
                .build();
    }
}