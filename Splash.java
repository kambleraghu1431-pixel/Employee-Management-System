package employee.management.system;



import javax.swing.*;
import java.awt.*;


public class Splash extends JFrame {
    public Splash(){
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/homeImage.jpg")); //its used for loading image from system resource
        Image i2 = i1.getImage().getScaledInstance(1170,650, Image.SCALE_DEFAULT); // it took image in other var and changed the size of it
        ImageIcon i3 = new ImageIcon(i2); //same image repeatation will arise problems so stored it in another var
        JLabel Image = new JLabel(i3); //JFrame cannot use image directlyu so we store it in lable sp that we use it in frame later
        Image.setBounds(0,0,1170,650);
        add(Image);

        setSize(1170,650);
        setLocation(200,50);
        setLayout(null);
        setVisible(true);
        //this section used for formatting the image

        try{
            Thread.sleep(5000);
            setVisible(false);
        }catch (Exception e){
            e.printStackTrace();
        }
        // this secyion is used for image visibility removing using exception handling

    }

    public static void main(String[] args) {
        new Splash(); // this is used for calling the function
    }

}

