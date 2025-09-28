/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package defencesystem;

/**
 *
 * @author Shashith
 */
public class DefenceSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DefenceObservable observable=new DefenceObservable();
        MainControllerWindow mc=new MainControllerWindow(observable);
        
        observable.addDefenceObserver(new HelicopterWindow(mc));
        observable.addDefenceObserver(new SubmarineWindow(mc));
        observable.addDefenceObserver(new TankWindow(mc));

        
    }
    
}
