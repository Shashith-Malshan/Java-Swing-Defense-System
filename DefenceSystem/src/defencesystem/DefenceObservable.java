/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package defencesystem;

import java.util.ArrayList;

/**
 *
 * @author Shashith
 */
public class DefenceObservable {
           private ArrayList <DefenceObserver>observerList=new ArrayList<>();
           
           public void addDefenceObserver(DefenceObserver defenceObserver){
               observerList.add(defenceObserver);
           
           }
           public void removeDefenceObserver(DefenceObserver defenceObserver){
               observerList.remove(defenceObserver);
            
           }
                   
           public void sendMessage(String message){
               for (DefenceObserver defenceObserver:observerList) {
                   defenceObserver.setMessage(message);
               }
           }
           
           public void sendPrivateMessage(String message,String observer){
               for (DefenceObserver defenceObserver:observerList) {
                   if(defenceObserver.toString().equalsIgnoreCase(observer)){
                      defenceObserver.setMessage(message);
                      break;
                   }
                   
               }
           }
           
            public void UpdateStatus(boolean status,String observer){
               for (DefenceObserver defenceObserver:observerList) {
                   if(observer.equalsIgnoreCase("General")){
                       defenceObserver.areaClearMessage(status);
                   }else{
                       if(defenceObserver.toString().equalsIgnoreCase(observer)){
                       defenceObserver.areaClearMessage(status);
                       break;
                   }
                   }
               }
           }
           
           public void setButtonController(int value){
               for(DefenceObserver defenceObserver:observerList){
                   defenceObserver.buttonController(value);
                  
               }
           }
            public void updateAmmoCount(int count){
                for(DefenceObserver defenceObserver:observerList){
                    defenceObserver.setAmmoCount(count);
                }
                    
            }
            public void updateSoldierCount(int count){
                for(DefenceObserver defenceObserver:observerList){
                    defenceObserver.setSoldierCount(count);
                }
                    
            }
            
            
            public int setAmmoAmt(String observer){
               for (DefenceObserver defenceObserver:observerList) {
                   if(defenceObserver.toString().equalsIgnoreCase(observer)){
                      return defenceObserver.parseAmmoCount();
                   }
                   
               }
               return 0;
            }
            public int setSoldierCount(String observer){
               for (DefenceObserver defenceObserver:observerList) {
                   if(defenceObserver.toString().equalsIgnoreCase(observer)){
                      return defenceObserver.parseSoldierCount();
                   }
                   
               }
               return 0;
            }
                        
            
            
            
            
           
    
    
    
}
