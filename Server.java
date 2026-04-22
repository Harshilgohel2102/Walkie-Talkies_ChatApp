import java.net.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
//import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.text.DefaultCaret;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

//import jdk.internal.org.jline.utils.InputStreamReader;
//import java.io.*;
public class Server extends JFrame{

    ServerSocket server;
    Socket socket;
    
    BufferedReader br;
    PrintWriter out;
    
    //Declare Components...
    private JLabel heading = new JLabel("Server Area");   
    private JTextArea messageArea = new JTextArea();
    private JTextField messageInput = new JTextField();
    private Font font = new Font("Roboto",Font.PLAIN,22);

    public Server(){
        try {
            server = new ServerSocket(12345);
            System.out.println("Server is ready to accept a connection.");
            System.out.println("Waiting....");
            socket = server.accept();
            
            br = new BufferedReader(new InputStreamReader(socket.
            getInputStream()));
            
            out = new PrintWriter(socket.getOutputStream());
            
            createGUI();
            handleEvents();
            startReading();
            //startWriting();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleEvents(){
        messageInput.addKeyListener(new KeyListener(){
            @Override
            public void keyTyped(KeyEvent e){

            }

            @Override
            public void keyPressed(KeyEvent e){

            }

            @Override
            public void keyReleased(KeyEvent e){
                //System.out.println("Key Released..."+e.getKeyCode());
                if(e.getKeyCode()==10){
                   // System.out.println("You Have Pressed Enter Button");
                    String contentToSend = messageInput.getText();
                    messageArea.append("Me :"+contentToSend+"\n");
                    out.println(contentToSend);
                    out.flush();
                    messageInput.setText("");
                    messageInput.requestFocus();
                }
            }
        });
    }

    private void createGUI(){
        //GUI Code...
        this.setTitle("Server Messanger[END]");
        this.setSize(600,700);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //Coding For Components...
        heading.setFont(font);
        messageArea.setFont(font);
        messageInput.setFont(font);
        
        heading.setIcon(new ImageIcon("Clogo.jpeg"));
        heading.setHorizontalTextPosition(SwingConstants.CENTER);
        heading.setVerticalTextPosition(SwingConstants.BOTTOM);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        
        messageArea.setEditable(false);
        messageInput.setHorizontalAlignment(SwingConstants.CENTER);

        //Layout Of Frame...
        this.setLayout(new BorderLayout());
        //Adding the components to the Frame...
        this.add(heading,BorderLayout.NORTH);
        JScrollPane jScrollPane = new JScrollPane(messageArea);
        this.add(jScrollPane,BorderLayout.CENTER);
        this.add(messageInput,BorderLayout.SOUTH);

        DefaultCaret caret = (DefaultCaret)messageArea.getCaret();
        caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);

        this.setVisible(true);
    }

    public void startReading() {
        Runnable r1 = () -> {
            System.out.println("Reader Started...");
            try {
                while (true) {
                    String msg = br.readLine();
                    if (msg.equals("exit")) {
                        System.out.println("Client terminated the chat");
                        JOptionPane.showMessageDialog(this, "Client Terminated The Chat");
                        messageInput.setEnabled(false);
                        socket.close();
                        break;
                    }
                    //System.out.println("Server: " + msg);
                    messageArea.append("Client :"+msg+"\n");
                }
            } catch (Exception e) {
                // e.printStackTrace();
                System.out.println("Connection Closed...");
            }
        };
        new Thread(r1).start();
    }

    public void startWriting(){
        Runnable r2=()->{
            System.out.println("Writer Started...");
            try{
                while(!socket.isClosed()){
                    BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in));
                    String content=br1.readLine();
                    
                    out.println(content);
                    out.flush();
                    
                    if(content.equals("exit")){
                        socket.close();
                        break;
                    }
                    
                }
            }catch(Exception e){
                //e.printStackTrace();
                System.out.println("Connection Closed...");
            }
        }; 
        new Thread(r2).start();
    }    
    public static void main(String args[]){
        System.out.println("This is server...going to start server");
        new Server();
    }
}