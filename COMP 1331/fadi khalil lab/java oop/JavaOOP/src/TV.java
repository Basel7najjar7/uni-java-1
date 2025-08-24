
public class TV {
	 int channel=1;
	 int volumeLevel=1;
	 boolean on=false;
	
	TV(){
		
	}
	
	public void turnOn() {
		on=true;
	}
	
	public void turnOff() {
		on=false;
	}
	
	public void setChannel(int newChannel) {
		if(on==true&&newChannel>=1&&newChannel<=120) {
			channel = newChannel;
		}
	}
	
	public void setVolume(int newVolumeLevel) {
		if(on==true&&newVolumeLevel>=1&&newVolumeLevel<=7) {
			volumeLevel=newVolumeLevel;
		}
	}
	
	public void channelUp() {
		this.channel = this.channel+1;
	}
	
	public void channelDown() {
		this.channel = this.channel-1;
	}
	
	public void volumeUp() {
		this.volumeLevel = this.volumeLevel+1;
	}
	
	public void cvolumeDown() {
		this.volumeLevel = this.volumeLevel-1;
	}
}
