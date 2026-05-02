package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportService
{
    @Autowired
    TransportRepository repo;

    public String addTransport(Transport t)
    {
        repo.save(t);
        return "Transport Added Successfully";
    }

    public String deleteTransport(int id)
    {
        repo.deleteById(id);
        return "Transport Deleted Successfully";
    }
}