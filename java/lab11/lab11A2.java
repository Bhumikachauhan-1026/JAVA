interface EventListener{
    void performEvent();
}
interface MouseListener extends EventListener{
    void mouseClicked();
    void mousePressed();
    void mouseReleased();
    void mouseMoved();
    void mouseDragged();
}
interface KeyListener extends EventListener{
    void keyPressed();
    void keyReleased();
}
abstract class AbstractEvent implements MouseListener, KeyListener{
    public void performEvent() {
        System.out.println("Event performed");
    }
    public void mouseClicked() {
        System.out.println("Mouse Clicked");
    }
    public void mousePressed() {
        System.out.println("Mouse Pressed");
    }
}
class EventDemo extends AbstractEvent{
    public void mouseReleased() {
        System.out.println("Mouse Released");
    }
    public void mouseMoved() {
        System.out.println("Mouse Moved");
    }
    public void mouseDragged() {
        System.out.println("Mouse Dragged");
    }
    public void keyPressed() {
        System.out.println("Key Pressed");
    }
    public void keyReleased() {
        System.out.println("Key Released");
    }
}
public class lab11A2 {
    public static void main(String[]args){
        EventDemo ob= new EventDemo();
        ob.performEvent();
        ob.mouseClicked();
        ob.mousePressed();
        ob.mouseReleased();
        ob.mouseMoved();
        ob.mouseDragged();
        ob.keyPressed();
        ob.keyReleased();
    }
}
