package org.example.moneyorderadv.Repositories

import org.example.moneyorderadv.DTO.TransactionResponse
import org.example.moneyorderadv.Model.*
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.NativeQuery
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface TransactionRepository : JpaRepository<Transaction, Long> {

    fun findTransactionByStatus(status: TransactionStatus): List<Transaction>

    @Query(
        """
        select t
        from Transaction t
        left join t.sourceAccount sa
        left join sa.user su
        left join t.targetAccount ta
        left join ta.user tu
        where t.status = :status
        """
    )
    fun findByStatusWithAccounts(@Param("status") status: TransactionStatus): List<Transaction>

    @Query(
        """
        select t
        from Transaction t
        left join t.sourceAccount sa
        left join sa.user su
        left join t.targetAccount ta
        left join ta.user tu
        order by t.id asc
        """
    )
    fun getAll(): List<Transaction>
}