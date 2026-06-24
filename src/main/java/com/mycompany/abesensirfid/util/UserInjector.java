/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.abesensirfid.util;

import com.mycompany.abesensirfid.service.AuthService;


/**
 *
 * @author ADVAN
 */
public class UserInjector {
      public static void main(String[] args) {
        AuthService userService = new AuthService();
        userService.registerUser("M.Kahfi Kurniawan ", "admin", "123"); 
    }
}
