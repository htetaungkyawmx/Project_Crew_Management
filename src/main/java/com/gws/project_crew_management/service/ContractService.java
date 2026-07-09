package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.ContractRequest;
import com.gws.project_crew_management.dto.response.ContractResponse;
import com.gws.project_crew_management.dto.response.ContractStatistics;
import com.gws.project_crew_management.entity.Contract;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ContractService {
    ContractResponse createContract(ContractRequest request);
    ContractResponse updateContract(String id, ContractRequest request);
    void deleteContract(String id);
    ContractResponse getContractById(String id);
    Page<ContractResponse> getAllContracts(String search, String crewId, String vesselId, String status, Boolean isActive, Pageable pageable);
    ContractResponse getActiveContractByCrew(String crewId);
    Page<ContractResponse> getExpiringContracts(int days, Pageable pageable);
    ContractStatistics getContractStatistics();
}
