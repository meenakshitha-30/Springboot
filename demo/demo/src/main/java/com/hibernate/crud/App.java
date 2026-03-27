package com.hibernate.crud;
import com.hibernate.crud.Exception.DuplicateOwnerFoundException;
import com.hibernate.crud.Exception.OwnerNotFoundException;
import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.service.OwnerService
import com.hibernate.crud.util.InputUtil;
import com.sun.jdi.event.ExceptionEvent;
import org.hibernate.boot.internal.ForeignKeyNameSource;

import javax.print.attribute.standard.MediaName;
import java.util.List;
import java.util.Scanner;

public class App {
    private OwnerService ownerService;
    public static void main(String[] args){
        App apps = new App();
        app.run();
    }
    public void run(){
        ownerService=new OwnerService() ;
           try(Scanner sc=new Scanner(System.in)) {
               do {
                   InputUtil.menus();
                   Int option = inputUtil.getInput(sc);
                   switch (option) {
                       case 1:
                           ownerService.saveOwner(InputUtil.getDetails(sc));
                           System.out.println("owner saved successfully");
                           break;
                       case 2:
                           break;
                       case 3:
                           break;
                       case 4:
                           break;
                       case 5:
                           List<OwnerDTO>ownerDTOSList=ownerService.findAllOwners();
                           ownerDTOSList.forEach(System.out::println);
                           break;

                       default:
                           System.out.println("Invalid option");
                   }
               } while (InputUtil.wantToContinue(sc));
           }catch(ExceptionEvent)

    }
}
