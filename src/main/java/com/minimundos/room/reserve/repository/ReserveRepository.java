package com.minimundos.room.reserve.repository;

import com.minimundos.room.reserve.model.Reserve;
import com.minimundos.room.reserve.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReserveRepository extends JpaRepository<Reserve, Long>{
}
