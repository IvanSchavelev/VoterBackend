package com.med.voter.repository

import java.util.Optional
import com.med.voter.domain.User
import org.springframework.data.repository.query.Param
//import org.springframework.data.repository.CrudRepository
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface UserRepository: JpaRepository<User, Long> {

    //fun existsByUsername(@Param("username") username: String): Boolean

    override fun findById(@Param("id") id: Long): Optional<User>

    fun findByUsername(@Param("username") username: String): Optional<User>

    //@Query("SELECT usr_id, usr_login, usr_name, usr_pwd, usr_active FROM usr WHERE usr_login = :str", nativeQuery = true)
    @Query("from User u where u.username = :str")
    fun findByUsername2(@Param("str") str: String): List<User>

    fun findByFullname(@Param("fullname") fullname: String): Optional<User>

    //@Query("SELECT usr_id, usr_login, usr_name, usr_pwd, usr_active FROM usr WHERE usr_name = :str", nativeQuery = true)
    @Query("from User u where u.fullname = :str")
    fun findByFullname2(@Param("str") str: String): List<User>

    //@Query("SELECT usr_id, usr_login, usr_name, usr_pwd, usr_active FROM usr WHERE usr_login LIKE concat('%',:str,'%') or usr_name LIKE concat('%',:str,'%')", nativeQuery = true)
    @Query("from User u where u.username like concat('%',:str,'%') or u.fullname like concat('%',:str,'%')")
    fun findByStr(@Param("str") str: String): List<User>

    //@Transactional
    //fun deleteByUsername(@Param("username") username: String)
}