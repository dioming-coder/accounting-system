package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/bills")  // 所有接口前面都要加 /bills
public class BillController {

    @Autowired
    private BillRepository billRepository;
    @Autowired
    private BillService billService;
    // 测试接口：检查服务器是否正常
    @GetMapping("/hello")
    public String sayHello() {
        return "记账系统后端运行中！";
    }

    // 新增一笔账（POST 请求）
    @PostMapping("/add")
    public String addBill(@RequestParam String category,
                          @RequestParam BigDecimal amount,
                          @RequestParam String type,
                          @RequestParam String remark) {
        Bill bill = new Bill();
        bill.setCategory(category);
        bill.setAmount(amount);
        bill.setType(type);
        bill.setRemark(remark);
        bill.setCreateTime(LocalDateTime.now());

        billRepository.save(bill);
        return "记账成功！ID：" + bill.getId();
    }

    @PostMapping("/delete/{id}")
    public String deleteBill(@PathVariable Long id) {
        billRepository.deleteById(id);
        return "删除成功！ID：" + id;
    }

    // 修改账单（Update）
    @PostMapping("/update/{id}")
    public String updateBill(@PathVariable Long id,
                             @RequestParam(required = false) String category,
                             @RequestParam(required = false) BigDecimal amount,
                             @RequestParam(required = false) String type,
                             @RequestParam(required = false) String remark) {
        // 根据ID查找账单
        Bill bill = billRepository.findById(id).orElse(null);
        if (bill == null) {
            return "账单不存在！";
        }

        // 只更新传了的字段（没传的就保持原样）
        if (category != null) bill.setCategory(category);
        if (amount != null) bill.setAmount(amount);
        if (type != null) bill.setType(type);
        if (remark != null) bill.setRemark(remark);

        // 保存（JPA检测到ID已存在就是更新，不是新增）
        billRepository.save(bill);
        return "修改成功！ID：" + id;
    }

    // 查询所有账单（GET 请求）
    @GetMapping("/list")
    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }
    // 统计接口：算总支出、总收入、结余
    @GetMapping("/statistics")
    public String getStatistics() {
        BigDecimal expense = billService.getTotalExpense();
        BigDecimal income = billService.getTotalIncome();
        BigDecimal balance = billService.getBalance();

        return String.format("总支出：%s 元\n总收入：%s 元\n结余：%s 元",
                expense, income, balance);
    }

    // 查询本月账单
    @GetMapping("/thisMonth")
    public List<Bill> getThisMonthBills() {
        return billService.getThisMonthBills();
    }
}