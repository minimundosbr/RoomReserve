package com.minimundos.room.reserve.services;

import com.minimundos.room.reserve.model.Reserve;
import com.minimundos.room.reserve.repository.ReserveRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReserveService {
    private final ReserveRepository reserveRepository;

    public ReserveService(ReserveRepository reserveRepository){
        this.reserveRepository = reserveRepository;
    }

    public List<Reserve> reserveList(){
        return reserveRepository.findAll();
    }

    public Optional<Reserve> searchById(Long id){
        return reserveRepository.findById(id);
    }

    public Reserve saveReserve(Reserve reserve){
        //The validation to avoid conflicts will appear here.
        return reserveRepository.save(reserve);
    }

    public void deleteReserve(Long id){
        reserveRepository.deleteById(id);
    }
}
