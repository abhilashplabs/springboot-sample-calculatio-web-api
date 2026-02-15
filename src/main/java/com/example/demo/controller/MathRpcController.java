package com.example.demo.controller;

import com.example.demo.entity.CalculationLog;
import com.example.demo.model.OperationRequest;
import com.example.demo.model.OperationResponse;
import com.example.demo.service.MathRpcService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/rpc")
public class MathRpcController {

    private final MathRpcService mathRpcService;

    public MathRpcController(MathRpcService mathRpcService) {
        this.mathRpcService = mathRpcService;
    }

    @PostMapping("/add")
    public OperationResponse add(@Valid @RequestBody OperationRequest request){
        int result = mathRpcService.performAddition(request.x(),request.y());
        return new OperationResponse(result,"ADDITION");
    }

    @PostMapping("/subtract")
    public OperationResponse subtract(@RequestBody OperationRequest request){
        int result = mathRpcService.performSubtraction(request.x(), request.y());
        return new OperationResponse(result,"SUBTRACTION");
    }

    @GetMapping("/history")
    public List<CalculationLog> getHistory(){
        return mathRpcService.getAllHistory();
    }

    @GetMapping("/{id}")
    public CalculationLog getById(@PathVariable long id){
        CalculationLog result = mathRpcService.getById(id);
        return result;
    }
}
