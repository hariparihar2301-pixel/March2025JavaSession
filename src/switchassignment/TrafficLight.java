package switchassignment;

public class TrafficLight {

	public static void main(String[] args) {
     String Light ="Green";
     switch (Light) {
	case "Red":
		System.out.println("Stop: "+Light);
		break;
	case "Yellow":
		System.out.println("zReady: "+Light);
		break;
	case "Green":
		System.out.println("Go: "+Light);
		break;

	default:
		System.out.println("Light is not coreect");
		break;
	}
	}

}
