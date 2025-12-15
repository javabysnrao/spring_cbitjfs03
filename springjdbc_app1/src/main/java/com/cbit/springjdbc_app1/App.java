package com.cbit.springjdbc_app1;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cbit.springjdbc_app1.dao.ActorDaoImpl;
import com.cbit.springjdbc_app1.model.Actor;

public class App {
    public static void main(String[] args) {
       
    	   ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
    	   ActorDaoImpl accDaoImpl = ctx.getBean("actorDao", ActorDaoImpl.class);
    	   
    	   Actor a = new Actor();
    	   a.setName("Ramcharan-Cherry");
    	   a.setRole("Hero");
    	   a.setRenumeration(700000);
    	   a.setAddress("Jubblihils-Hyderabad");
    	   a.setId(4);
    	   
    	   /*int i = accDaoImpl.saveActor(a);
    	   if(i>0)
    		   System.out.println("Actor Details are saved successfully");
    	   else
    		   System.out.println("Actor Details are failed to insert");
    	  */
    	   
    	   /*int i = accDaoImpl.deleteActorById(3);
    	   if(i>0)
    		   System.out.println("Actor Deleted");
    	   else
    		   System.out.println("Actor Deletion Failed");*/
    	   
    	   /*int i = accDaoImpl.updateActor(a);
    	   if(i>0)
    		   System.out.println("Actor Details are updated successfully");
    	   else
    		   System.out.println("Updation Failed");*/
    	   
    	   List<Actor> alist = accDaoImpl.getAllActors();
    	   for(Actor a1:alist) {
    		   System.out.println(a1.getId()+"  "+a1.getName()+"  "+a1.getRole()+"  "+a1.getRenumeration()+"  "+a1.getAddress());
    	   }
    	   
    }
}
