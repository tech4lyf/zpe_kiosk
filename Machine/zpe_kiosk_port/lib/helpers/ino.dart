import 'dart:async';

import 'package:flutter/material.dart';

import '../main.dart';

class InactivityNavigatorObserver extends NavigatorObserver {
  @override
  void didPush(Route<dynamic> route, Route<dynamic>? previousRoute) {
    super.didPush(route, previousRoute);
    InactivityHandler.instance.resetTimer();
  }

  @override
  void didPop(Route<dynamic> route, Route<dynamic>? previousRoute) {
    super.didPop(route, previousRoute);
    InactivityHandler.instance.resetTimer();
  }
}

class InactivityHandler {
  static final InactivityHandler instance = InactivityHandler._internal();
  Timer? _inactivityTimer;
  final Duration inactivityDuration = Duration(seconds: 60);

  InactivityHandler._internal();

  void startTimer(BuildContext context) {
    String? routeName = ModalRoute.of(context)?.settings.name;

    print("ROUTENAME::${routeName}");
    _inactivityTimer?.cancel();
    _inactivityTimer = Timer(inactivityDuration, () => _showInactivityDialog(context));
  }

  void resetTimer([BuildContext? context]) {
    _inactivityTimer?.cancel();
    if (context != null) startTimer(context);
  }

  void _showInactivityDialog(BuildContext context) {
    showDialog(
      context: context,
      barrierDismissible: false,
      builder: (context) => CountdownDialog(),
    );
  }
}

class CountdownDialog extends StatefulWidget {
  @override
  _CountdownDialogState createState() => _CountdownDialogState();
}

class _CountdownDialogState extends State<CountdownDialog> {
  int countdown = 10;
  Timer? dialogTimer;

  @override
  void initState() {
    super.initState();
    dialogTimer = Timer.periodic(Duration(seconds: 1), (timer) {
      setState(() {
        countdown--;
        if (countdown == 0) {
          timer.cancel();
          Navigator.of(context).pop(); // Close the dialog
          // Navigator.of(context).pushReplacementNamed('/homepage'); // Navigate to homepage
          Navigator.of(context).pushReplacement(
            MaterialPageRoute(builder: (context) => ZpeMain()),
          );
        }
      });
    });
  }

  @override
  void dispose() {
    dialogTimer?.cancel();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return AlertDialog(
      title: Text('Do you need more time?'),
      content: Column(
        mainAxisSize: MainAxisSize.min,
        children: [
          Text("You will be redirected to the homepage in $countdown seconds."),
          SizedBox(height: 10),
          Stack(
            alignment: Alignment.center,
            children: [
              CircularProgressIndicator(
                value: (10 - countdown) / 10,
              ),
              Text('$countdown s'),
            ],
          ),
        ],
      ),
      actions: [
        TextButton(
          onPressed: () {
            dialogTimer?.cancel();
            InactivityHandler.instance.resetTimer(context);
            Navigator.of(context).pop(); // Close the dialog
          },
          child: Text('Yes'),
        ),
        TextButton(
          onPressed: () {
            dialogTimer?.cancel();
            Navigator.of(context).pop(); // Close the dialog
            // Navigator.of(context).pushReplacementNamed('/homepage'); // Navigate to homepage
            Navigator.of(context).pushReplacement(
              MaterialPageRoute(builder: (context) => ZpeMain()),
            );
          },
          child: Text('No'),
        ),
      ],
    );
  }
}