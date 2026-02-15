package com.example.demo.service;

import com.example.demo.entity.CalculationLog;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CalculationLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class MathRpcService {

    private final CalculationLogRepository calculationLogRepository;

    public MathRpcService(CalculationLogRepository calculationLogRepository) {
        this.calculationLogRepository = calculationLogRepository;
    }


    public int performAddition(int x, int y ){

        int sum =  x + y;
        CalculationLog log = new CalculationLog();

        log.setOperation("ADD");
        log.setInputA(x);
        log.setInputB(y);
        log.setResult(sum);
        log.setTimestamp(LocalDateTime.now());

        calculationLogRepository.save(log);
        return sum;

    }

    public int performSubtraction(int x, int y) {
        return x - y;
    }

    public List<CalculationLog> getAllHistory() {
        List<CalculationLog> history =  calculationLogRepository.findAll();
              if(history.isEmpty()) {
                  throw new ResourceNotFoundException("History is not available");
              }
              return history;
    }


    public CalculationLog getById(long id) {
        return calculationLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found with given id : "+id));
    }
}
