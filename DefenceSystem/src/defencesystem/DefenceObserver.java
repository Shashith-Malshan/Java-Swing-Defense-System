/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package defencesystem;

/**
 *
 * @author Shashith
 */
public interface DefenceObserver {
    void setMessage(String message);
    
    void areaClearMessage(boolean status);
    
    void buttonController(int value);
    
    void setAmmoCount(int count);
    
    void setSoldierCount(int count);
   // @Override
     
    int parseAmmoCount();
    
    int parseSoldierCount();
}
