package com.sneha.fault_diagnosis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sneha.fault_diagnosis.model.FaultLog;
import com.sneha.fault_diagnosis.repository.FaultRepository;

@Service
public class FaultHistoryService {

    @Autowired
    private FaultRepository faultRepository;

    public FaultLog save(FaultLog log) {
        return faultRepository.save(log);
    }

    public List<FaultLog> getAllHistory() {
        return faultRepository.findAll();
    }
}