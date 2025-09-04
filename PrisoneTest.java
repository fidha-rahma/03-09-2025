public class PrisoneTest {
    public static void main(String[] args) {
        Prisoner twitch = new Prisoner();
        twitch.name = "Twitch";
        twitch.height = 1.75;
        twitch.sentence = 3;

        Prisoner bubba = new Prisoner();
        bubba.name = "Bubba";
        bubba.height  = 1.80;
        bubba.sentence = 5;

        System.out.println(bubba);
        System.out.println(twitch);

        Camera remote1 = new Camera();
        remote1.record();

        Tv remote2 = new Tv();
        remote2.menu();

        bubba.think();
    }
}

        class Camera{
            public void record(){
                System.out.println("camera sedang merekam...");
            }

            public void record() {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'record'");
            }
   
        }
        class TV{
            public void menu(){
                System.out.println("TV menyampaikan menu....");
            }

        
            
        }
