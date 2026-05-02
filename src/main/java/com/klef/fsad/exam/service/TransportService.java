package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportService 
{
    @Autowired
    private TransportRepository repo;

    // Add Transport
    public Transport addTransport(Transport t) 
    {
        return repo.save(t);
    }

    // Delete Transport
    public String deleteTransport(int id) 
    {
        Optional<Transport> t = repo.findById(id);

        if(t.isPresent()) 
        {
            repo.deleteById(id);
            return "Deleted Successfully";
        }
        else 
        {
            return "Transport Not Found";
        }
    }
}