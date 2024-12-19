package com.sibkm.serverapp.repository;

import com.sibkm.serverapp.DTO.RoleDTO;
import com.sibkm.serverapp.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    // Tambahkan query untuk mengambil RoleDTO
    @Query("SELECT new com.sibkm.serverapp.DTO.RoleDTO(r.id_role, r.role, " +
            "(SELECT new com.sibkm.serverapp.DTO.PriviledgeDTO(p.id_priviledge, p.priviledge) " +
            "FROM Priviledge p WHERE element (p.roles).id_role = r.id_role)) " +
            "FROM Role r")
    List<RoleDTO> findAllRoleDTOs();
}
