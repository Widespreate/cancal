package com.jobs.handler;

import com.jobs.pojo.Employee;
import org.springframework.stereotype.Component;
import top.javatool.canal.client.annotation.CanalTable;
import top.javatool.canal.client.handler.EntryHandler;

@CanalTable("t_employee")
@Component
public class EmployeeHandler implements EntryHandler<Employee> {

    @Override
    public void insert(Employee employee) {
        System.out.println("添加了：" + employee);
        //这里可以将数据添加到同步的目标库中，比如 redis 缓存
    }

    @Override
    public void update(Employee before, Employee after) {
        System.out.println("更新前：" + before);
        System.out.println("更新后：" + after);
        //这里可以将数据更新到同步的目标库中，比如 redis 缓存
    }

    @Override
    public void delete(Employee employee) {
        System.out.println("删除了：" + employee);
        //这里可以将数据从同步的目标库中删除掉，比如 redis 缓存
    }
}
