package com.cbit.springjdbc_app2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cbit.springjdbc_app2.config.AppConfig;
import com.cbit.springjdbc_app2.dao.impl.PlayerDaoImpl;
import com.cbit.springjdbc_app2.model.Player;

public class App {
    public static void main(String[] args) {
       ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
       PlayerDaoImpl pdaoimpl = ctx.getBean("playerDaoImpl", PlayerDaoImpl.class);
       
       Player p = new Player();
       p.setJersyNumber(18);
       p.setPlayerName("Kohli");
       p.setGender("Male");
       p.setCategory("Batsman");
       p.setScoredRuns(25000);
       int i = pdaoimpl.savePlayer(p);
       if(i>0)
    	   System.out.println(i+" Player Info Saved Successfully");
       else
    	   System.out.println("Player is not saved");
    }
}
