
package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.baozistore.model.Cliente;
import com.baozistore.repository.ClienteRepository;



public interface ClienteRepository extends JpaRepository<Cliente, Long> {
	boolean existsByNome(String nome);
	

}
