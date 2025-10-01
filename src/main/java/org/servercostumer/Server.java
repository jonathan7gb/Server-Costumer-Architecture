package org.servercostumer;

import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {

        try(ServerSocket sockerServer = new ServerSocket(8080)){
            System.out.println("Server Started and waiting for connection");

        }catch(Exception e){
            e.printStackTrace();
        }

    }
}
