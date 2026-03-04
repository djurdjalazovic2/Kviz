/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author admin
 */
public class PokreniServer extends Thread {

    private ServerSocket serverskiSoket;
    boolean kraj = false;
    private Socket s;

    @Override
    public void run() {
        try {
            serverskiSoket = new ServerSocket(9000);
            System.out.println("Server pokrenut");
            while (!kraj) {
                if (controller.Controller.getInstance().getLimit() >= controller.Controller.getInstance().getUspesnoPrijavljeni().size()) {
                     s = serverskiSoket.accept();
                    System.out.println("Klijent prihvacen");
                    ObradaKlijentskihZahteva nit = new ObradaKlijentskihZahteva(s);
                    controller.Controller.getInstance().getPrijavljeni().add(nit);
                    nit.start();
                } else {
                    kraj = true;
                    s.close();
                    return;
                    
                }

            }
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

}
