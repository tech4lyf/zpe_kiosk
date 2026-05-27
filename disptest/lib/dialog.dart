import 'package:flutter/widgets.dart';
import 'package:stylish_dialog/stylish_dialog.dart';

void dialog({required String msg, required bool isError, required BuildContext context})
{
  StylishDialog dialog = StylishDialog(
    context: context,
    alertType: isError?StylishDialogType.ERROR:StylishDialogType
        .SUCCESS,
    style: DefaultStyle(
    ),
    title: Text('Alert'),
    content: Text(
      '$msg',style: TextStyle(
        fontSize: 20
    ),
      textAlign: TextAlign.center,
    ),
  );
  dialog.show();
}