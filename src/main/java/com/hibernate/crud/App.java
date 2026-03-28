package com.hibernate.crud;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;
import com.hibernate.crud.service.OwnerService;
import com.hibernate.crud.service.Impl.OwnerServiceImpl;
import com.hibernate.crud.Util.InputUtil;

import java.util.List;
import java.util.Scanner;

public class App {
    private OwnerService ownerService;
    public static void main (String[] args){
        App app = new App();
        app.run();
    }
    public void run()
    {
        ownerService=new OwnerServiceImpl();//dynamic binding
        try(Scanner sc = new Scanner(System.in)){
            do{
                InputUtil.menus();
                int option=InputUtil.getInput(sc);
                switch (option){
                    case 1:
                        ownerService.saveOwner(InputUtil.getOwner(sc));
                        System.out.println("owner saved successfully");
                        break;
                    case 2:
                        OwnerDTO ownerDto=ownerService.findOwner(InputUtil.getInput(sc));
                        System.out.println(ownerDto);
                        break;
                    case 3:
                        int ownerId=InputUtil.getOwnerId(sc);
                        String petName=InputUtil.getPetName(sc);
                        ownerService.updatePetDetails(ownerId,petName);
                        System.out.println("Update pet name successfully");
                        break;
                    case 4:
                        ownerId=InputUtil.getOwnerId(sc);
                        ownerService.deleteOwner(ownerId);
                        System.out.println("Owner deleted successfully");
                        break;
                    case 5:
                        List<OwnerDTO> ownerDTOList=ownerService.findAllOwners();
                        ownerDTOList.forEach(System.out::println);
                        break;
                    default:
                        System.out.println("Invalid option");
                }
            }while (InputUtil.wantToContinue(sc));
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}