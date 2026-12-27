import java.util.Scanner;
import java.util.HashMap;
import java.util.Random;



public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String month="";
        String day="";
        String time="";
        String hour="";
        String[] input = sc.nextLine().split(",");

        // Write your code here
        
        HashMap<String, Integer> map = new HashMap<>();
        for(String i : input) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        // Month
        if(map.get("1")>0){
            month+="1";
            for(int i=2; i>=0; i--){
                if(map.get(String.valueOf(i))>0){
                    month+=String.valueOf(i);
                }
            }
            if(month=="1"){
                month="";
            }

        } else if(map.get("0")>0){
            month+="0";
            for(int i=9; i>0; i--){
                if(map.get(String.valueOf(i))>0){
                    month+=String.valueOf(i);
                }
            }
            if(month=="0"){
                month="";
            }
            
        }
        //DAY
        if(month=="2"){
            if(map.get("2")>0){
                day+="2";
                for(int i=8; i>=0; i--){
                    if(map.get(String.valueOf(i))>0){
                        day+=String.valueOf(i);
                    }
                }
                if(day=="2"){
                    day="";
                }

            } else if(map.get("1")>0){
                day+="1";
                for(int i=9; i>0; i--){
                    if(map.get(String.valueOf(i))>0){
                        day+=String.valueOf(i);
                    }
                }
                if(day=="1"){
                    day="";
                }

            } else if(map.get("0")>0){
                day+="0";
                for(int i=9; i>0; i--){
                    if(map.get(String.valueOf(i))>0){
                        day+=String.valueOf(i);
                    }
                }
                if(day=="0"){
                    day="";
                }

            }
        }
        else if(map.get("3")>0){
            day+="3";
            for(int i=1; i>=0; i--){
                if(map.get(String.valueOf(i))>0){
                    day+=String.valueOf(i);
                }
            }
            if(day=="3"){
                day="";
            }

        } else if(map.get("2")>0){
            day+="2";
            for(int i=9; i>=0; i--){
                if(map.get(String.valueOf(i))>0){
                    day+=String.valueOf(i);
                }
            }
            if(day=="2"){
                day="";
            }
            
        } else if(map.get("1")>0){
            day+="1";
            for(int i=9; i>0; i--){
                if(map.get(String.valueOf(i))>0){
                    day+=String.valueOf(i);
                }
            }
            if(day=="1"){
                day="";
            }
            
        } else if(map.get("0")>0){
            day+="0";
            for(int i=9; i>0; i--){
                if(map.get(String.valueOf(i))>0){
                    day+=String.valueOf(i);
                    
                }
            }
            if(day=="0"){
                day="";
            }
            
        }

        // Time
        if(map.get(1)>0){
            time+="1";
            for(int i=2; i>=0; i--){
                if(map.get(String.valueOf(i))>0){
                    time+=String.valueOf(i);
                    map.put(String.valueOf(i), map.get(String.valueOf(i))-1);
                    break;
                }
            }
            if(time=="1"){
                time="";
                map.put("1", map.get("1")+1);
            }

        } else if(map.get(0)>0){
            time+="0";
            for(int i=2; i>=0; i--){
                if(map.get(String.valueOf(i))>0){
                    time+=String.valueOf(i);
                    map.put(String.valueOf(i), map.get(String.valueOf(i))-1);
                    break;
                }
            }
            if(time=="0"){
                time="";
                map.put("0", map.get("0")+1);
            }
                
            }
            if(time=="0"){
                time="";
            }
            
        }
    }
} 
    
