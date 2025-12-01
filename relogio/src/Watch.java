public class Watch {
    Pointer hour = new Pointer();
    Pointer minute = new Pointer();
    Pointer second = new Pointer();

    // Metodo setTime deve ler as horas, minutos e segundos e transformar num pointer pela regra
    // exemplificada em: 15 minutos -> Ponteiro 3
    void setTime(int hour, int minute, int second){
        this.hour.number = hour;
        this.minute.number = (minute>=0 && minute < 5) ? 12 : minute/5;
        this.second.number = (second>=0 && second < 5) ? 12 : second/5;
    }
    int readHour(){
        return this.hour.number;
    }
    int readMinute(){
        return (this.minute.number == 12) ? 0 : this.minute.number * 5;
    }
    int readSecond(){
        return (this.second.number == 12) ? 0 : this.second.number * 5;
    }
}
