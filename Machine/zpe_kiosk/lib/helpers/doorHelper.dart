import 'package:zpe_kiosk/helpers/EmbeddedHelper.dart';

class DoorHelper{
  void dispense(EmbeddedHelper embed,String amt){
    print("SENDING DATA FOR $amt");
    int amt1 = int.parse(amt);

    int upp_denomination = 500;
    int low_denomination = 100;

    int num2 = amt1 ~/ upp_denomination;
    int upcount1 = num2 ~/ 10;
    int upcount2 = num2 % 10;
    int num3 = amt1 % upp_denomination ~/ low_denomination;

    int xCount=num2+num3;
    if(xCount<10) {
      print("BELOW 10");
      embed.sendCmd("*F20${xCount}#");
      Future.delayed(Duration(seconds: 1)).then((value){
        embed.sendCmd("*F2ST#");
      });
    }
    else{
      print("ABOVE 10");
      embed.sendCmd("*F2${xCount}#");
      Future.delayed(Duration(seconds: 1)).then((value){
        embed.sendCmd("*F2ST#");
      });
    }

  }
}