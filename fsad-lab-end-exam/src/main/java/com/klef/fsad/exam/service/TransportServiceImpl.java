package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportServiceImpl implements TransportService
{
    @Autowired
    private TransportRepository repo;

    @Override
    public Transport addTransport(Transport t) 
    {
        if (t.getTransportId() == null)
        {
            throw new RuntimeException("Transport ID must not be null");
        }

        return repo.save(t);
    }

    @Override
    public String deleteTransport(int id) 
    {
        if(repo.existsById(id))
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