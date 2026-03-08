package com.example.leave;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class LeaveController {

    private final LeaveRepository leaveRepository;

    public LeaveController(LeaveRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }

    // =============================
    // フォーム表示
    // =============================
    @GetMapping("/continue")
    public String showForm() {
        return "leave-form";
    }

    // =============================
    // 新規登録（Create）
    // =============================
    @PostMapping("/submit")
    public String submit(
            @RequestParam String name,
            @RequestParam String date,
            @RequestParam String reason,
            @RequestParam String category,
            @RequestParam String status
    ) {
        Leave leave = new Leave();
        leave.setName(name);
        leave.setDate(date);
        leave.setReason(reason);
        leave.setCategory(category);
        leave.setStatus(status);

        leaveRepository.save(leave);

        return "redirect:/list";

    }

// =============================
    // 一覧表示（Read）
    // =============================


    @GetMapping("/list")
    public String showList(Model model) {
        List<Leave> leaveList = leaveRepository.findAll();
        model.addAttribute("leaveList", leaveList);
        return "list";
    }

    // =============================
    // 削除（Delete）
    // =============================


    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        leaveRepository.deleteById(id);
        return "redirect:/list";
    }

    // =============================
    // 編集画面表示
    // =============================


    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(()
                        -> new IllegalArgumentException("Invalid ID"));
        model.addAttribute("leave", leave);
        return "edit-form";
    }


    // =============================
    // 更新処理（Update）
    // =============================

    @PostMapping("/update/{id}")
    public String update(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String date,
            @RequestParam String reason,
            @RequestParam String category,
            @RequestParam String status

    ) {
        Leave leave = leaveRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("Invalid ID"));
        leave.setName(name);
        leave.setDate(date);
        leave.setReason(reason);
        leave.setCategory(category);
        leave.setStatus(status);


        leaveRepository.save(leave);

        return "redirect:/list";

    }


}

