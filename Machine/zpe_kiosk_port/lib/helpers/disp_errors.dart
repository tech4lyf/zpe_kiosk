import 'package:shared_preferences/shared_preferences.dart';

String getErrorFromCode(String code) {
  switch (code) {
    case "30":
      return "Good";
    case "31":
      return "Normal stop";
    case "32":
      return "Pickup error";
    case "33":
      return "JAM at CHK 1,2 Sensor";
    case "34":
      return "Overflow bill";
    case "35":
      return "JAM at EXIT Sensor or EJT Sensor";
    case "36":
      return "JAM at DIV Sensor";
    case "37":
      return "Undefined command";
    case "38":
      return "Upper Bill- End";
    case "3A":
      return "Counting Error (between CHK3,4 Sensor and DIV Sensor)";
    case "3B":
      return "Note request error";
    case "3C":
      return "Counting Error (between DIV Sensor and EJT Sensor)";
    case "3D":
      return "Counting Error (between EJT Sensor and EXIT Sensor)";
    case "3F":
      return "Reject Tray is not recognized";
    case "40":
      return "Lower Bill- End";
    case "41":
      return "Motor Stop";
    case "42":
      return "JAM at Div Sensor";
    case "43":
      return "Timeout (From DIV Sensor to EJT Sensor)";
    case "44":
      return "Over Reject";
    case "45":
      return "Upper cassette is not recognized";
    case "46":
      return "Lower cassette is not recognized";
    case "47":
      return "Dispensing timeout";
    case "48":
      return "JAM at EJT Sensor";
    case "49":
      return "Diverter solenoid or SOL Sensor error";
    case "4A":
      return "SOL Sensor error";
    case "4C":
      return "JAM at CHK3,4 Sensor";
    case "4E":
      return "Purge error (Jam at Div Sensor)";
    case "DEVNOTCON":
      return "Dispenser not Connected";
    default:
      return "Unknown code";
  }
}

Future<void> writeDispError(String? code) async {
  SharedPreferences prefs = await SharedPreferences.getInstance();
  prefs.setString('eCode', code!); //
}

Future<String> readDispError() async {
  SharedPreferences prefs = await SharedPreferences.getInstance();
  print("ECODE::${prefs.getString('eCode')}");
  return prefs.getString('eCode')??"";
}
