package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.response.DashboardResponse;
import com.gws.project_crew_management.repository.*;
import com.gws.project_crew_management.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final CrewRepository crewRepository;
    private final CertificateRepository certificateRepository;
    private final ContractRepository contractRepository;
    private final AccidentRepository accidentRepository;
    private final InjuryRepository injuryRepository;

    @Override
    public DashboardResponse getDashboardStats() {
        long totalCrew = crewRepository.count();
        long activeCrew = crewRepository.countByIsActive(true);

        LocalDate today = LocalDate.now();
        long expiredCertificates = certificateRepository.countByExpiryDateBefore(today);
        long expiringSoon = certificateRepository.countByExpiryDateBetween(today, today.plusDays(30));

        long activeContracts = contractRepository.countByStatus(String.valueOf(com.gws.project_crew_management.enums.ContractStatus.ACTIVE));
        long contractsExpiringSoon = contractRepository.countByEndDateBetween(today, today.plusDays(30));

        DashboardResponse.DashboardStats stats = DashboardResponse.DashboardStats.builder()
                .totalCrew(totalCrew)
                .activeCrew(activeCrew)
                .expiredCertificates(expiredCertificates)
                .expiringSoon(expiringSoon)
                .activeContracts(activeContracts)
                .contractsExpiringSoon(contractsExpiringSoon)
                .build();

        return DashboardResponse.builder()
                .stats(stats)
                .certificateExpiry(getCertificateExpiryList())
                .contractExpiry(getContractExpiryList())
                .recentActivities(getRecentActivitiesList())
                .upcomingEvents(getUpcomingEventsList())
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
        return new ArrayList<>();
    }

    private List<DashboardResponse.ContractExpiry> getContractExpiryList() {
        return new ArrayList<>();
    }

    private List<DashboardResponse.RecentActivity> getRecentActivitiesList() {
        return new ArrayList<>();
    }

    private List<DashboardResponse.UpcomingEvent> getUpcomingEventsList() {
        return new ArrayList<>();
    }
}