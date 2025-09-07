package com.minimundos.room.reserve.repository;

import com.minimundos.room.reserve.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; //Essa biblioteca nativa do Java, impede de retornar valores nulos, forçando o desenvolvedor a validar se não temos valores em branco na pesquisa.)

public interface UserRepository extends JpaRepository<User, Long>{
    //Consulta para encontrar o usuario pelo e-mail: (Pode ser usado para criar mais pesquisas.)
    Optional<User> findByEmail(String email);
}
