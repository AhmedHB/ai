package com.example.demo.workflow;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkerResponse {
    private List<String> workerResponses = new ArrayList<>();
    private String analysis = "";

    public void addWorkerResponse(String workerResponse) {
        workerResponses.add(workerResponse);
    }
}
