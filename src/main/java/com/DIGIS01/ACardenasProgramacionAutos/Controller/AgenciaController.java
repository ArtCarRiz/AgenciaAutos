/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DIGIS01.ACardenasProgramacionAutos.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.DIGIS01.ACardenasProgramacionAutos.ML.Result;
import org.springframework.beans.factory.annotation.Autowired;
import com.DIGIS01.ACardenasProgramacionAutos.DAO.AgenciaDAOImplementation;
import org.springframework.ui.Model;

/**
 *
 * @author digis
 */
@Controller
@RequestMapping("Agencia")
public class AgenciaController {

    @Autowired
    private AgenciaDAOImplementation agenciaDAOImplementation;

    @GetMapping
    public String index(Model model) {
        Result result = new Result();

        result = agenciaDAOImplementation.GetAll();
        
        model.addAttribute("agencias", result.objects);
        
        
        
        
        return "Agencia";
    }

}
