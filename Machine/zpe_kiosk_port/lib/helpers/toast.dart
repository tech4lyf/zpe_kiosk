import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:fluttertoast/fluttertoast.dart';
import 'package:stylish_dialog/stylish_dialog.dart';
import 'package:zpe_kiosk/l10n/l10n.dart';

void toast(String msg) {
  Fluttertoast.showToast(
      msg: msg,
      toastLength: Toast.LENGTH_LONG,
      timeInSecForIosWeb: 1);
}

void dialog({required String msg, required bool isError, required BuildContext context})
{
  StylishDialog dialog = StylishDialog(
    context: context,
    alertType: isError?StylishDialogType.ERROR:StylishDialogType
        .SUCCESS,
    style: DefaultStyle(
    ),
    title: Text(L10n.translate('Alert')),
    content: Text(
        '$msg',style: TextStyle(
      fontSize: 20
    ),
    textAlign: TextAlign.center,
    ),
  );
  dialog.show();
}

void proceedDialog({required String msg,required String title, required bool isError, required BuildContext context, required onTap})
{
  StylishDialog dialog = StylishDialog(
    context: context,
    alertType: isError?StylishDialogType.ERROR:StylishDialogType
        .SUCCESS,
    style: DefaultStyle(
    ),
    title: Text(title),
    content: Column(
      children: [
        Text(
        '$msg',style: TextStyle(
          fontSize: 20
      ),
        textAlign: TextAlign.center,
      ),
        Row(
          mainAxisAlignment: MainAxisAlignment.end,
          crossAxisAlignment: CrossAxisAlignment.end,
          children: [

            TextButton(onPressed: (){
              Navigator.pop(context);
            }, child: Text("Cancel",style: TextStyle(color: Colors.red),)),
            TextButton(onPressed: onTap, child: Text("Proceed",style: TextStyle(color: Colors.green),)),
          ],
        )
    ]
    ),
  );
  dialog.show();
}


void showLoadingDialog({required BuildContext context, required Function onCancel}) {
    showDialog(
      context: context,
      barrierDismissible: false,
      builder: (BuildContext context) {
        return LoadingDialog(onCancel: onCancel);
      },
    );

}
void dismissLoadingDialog(BuildContext context) {
  Navigator.of(context).pop();
}

class LoadingDialog extends StatefulWidget {
  final Function onCancel;

  LoadingDialog({Key? key, required this.onCancel}) : super(key: key);

  @override
  _LoadingDialogState createState() => _LoadingDialogState();
}

class _LoadingDialogState extends State<LoadingDialog> {
  @override
  Widget build(BuildContext context) {
    return Dialog(
      elevation: 0,
      backgroundColor: Colors.transparent,
      child: Container(
        decoration: BoxDecoration(
          color: Colors.white,
          borderRadius: BorderRadius.circular(10),
        ),
        padding: EdgeInsets.all(20),
        child: Column(
          mainAxisSize: MainAxisSize.min,
          children: <Widget>[
            CircularProgressIndicator(),
            SizedBox(height: 20),
            Text(L10n.translate('Loading...')),
            SizedBox(height: 20),
            GestureDetector(
              onTap: widget.onCancel as void Function()?,
              // child: Icon(Icons.close, color: Colors.grey),
              child: Text(L10n.translate("Cancel")),
            ),
          ],
        ),
      ),
    );
  }
}