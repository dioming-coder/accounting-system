package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    // 计算总支出
    public BigDecimal getTotalExpense() {
        List<Bill> bills = billRepository.findAll();
        return bills.stream()
                .filter(bill -> "支出".equals(bill.getType()))
                .map(Bill::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // 计算总收入
    public BigDecimal getTotalIncome() {
        List<Bill> bills = billRepository.findAll();
        return bills.stream()
                .filter(bill -> "收入".equals(bill.getType()))
                .map(Bill::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // 计算结余
    public BigDecimal getBalance() {
        return getTotalIncome().subtract(getTotalExpense());
    }

    // 获取本月账单
    public List<Bill> getThisMonthBills() {
        YearMonth now = YearMonth.now();
        LocalDateTime startOfMonth = now.atDay(1).atStartOfDay();
        LocalDateTime endOfMonth = now.atEndOfMonth().atTime(23, 59, 59);

        return billRepository.findAll().stream()
                .filter(bill -> {
                    LocalDateTime createTime = bill.getCreateTime();
                    return createTime != null &&
                            !createTime.isBefore(startOfMonth) &&
                            !createTime.isAfter(endOfMonth);
                })
                .toList();
    }
}