package com.example.validationsample.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.validationsample.form.CalcForm;

@Controller
public class ValidationController {
  

  @ModelAttribute
  public CalcForm setupForm() {
    return new CalcForm();
  }

  
  @GetMapping( "/show" )
  public String showView() {
    return "entry";
  }
  
  @PostMapping( "/calc" )
  public String confirmView( @Validated CalcForm form, BindingResult result, Model model ) {
    
    if ( result.hasErrors() ) {
      return "entry";
    }
    
    Integer calcResult = form.getLeftNum() + form.getRightNum();
    model.addAttribute( "result", calcResult );
    return "confirm";
    
  }

}
