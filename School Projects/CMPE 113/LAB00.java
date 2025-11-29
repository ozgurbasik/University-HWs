public class LAB00 {
    public static void main(String[] args) {
        System.out.println("hello world_java");
        System.out.println(15/4);
}}
/*
         if(Travel_time > Phase_Change){
            
            int mod = Travel_time%Phase_Change;

            //We are not going to wait while traveling
            if(mod == 0){if((Travel_time / Phase_Change)%2 == 0){
                total_time = (Travel_time * Routes_taken); return total_time;}}

            //We are going to wait in every island we visit    
            if(mod == 0){
                if((Travel_time / Phase_Change)%2 == 1){
                    total_time = (Travel_time * Routes_taken) + (Phase_Change * Routes_taken); return total_time;}}
            
            //We are going to wait every island plus phase change to complete        
            if(mod != 0){
                if((Travel_time / Phase_Change)%2 == 1){
                    total_time = (Routes_taken * Travel_time) + (Routes_taken * (Phase_Change - mod));return total_time;}}

            // We are going to wait a full phase change in every Travel_time / Phase_Change amount of routes         
            if(mod != 0){
                if((Travel_time / Phase_Change)%2 == 0){
                    total_time = (Routes_taken * Travel_time) ;return total_time;}}        
 */