package com.example.demo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // 账单编号（自动递增）

    private String category;  // 分类：餐饮、交通、购物等

    private BigDecimal amount;  // 金额（用 BigDecimal 防止浮点误差）

    private String type;  // 类型：收入 或 支出

    private String remark;  // 备注

    private LocalDateTime createTime;  // 创建时间

    // 构造方法
    public Bill() {}

    // Getter 和 Setter（必须写，Spring 要用）
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}