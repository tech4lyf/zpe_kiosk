import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';

class PinPage extends StatefulWidget {
  @override
  _PinPageState createState() => _PinPageState();
}

class _PinPageState extends State<PinPage> {
  String enteredPin = '';




  void _checkPinAndNavigate(BuildContext context) {
    // For simplicity, assuming the correct PIN is '1234'
    if (enteredPin == '1234') {
      Navigator.pushReplacement(
        context,
        MaterialPageRoute(builder: (context) => SettingsPage()),
      );
    } else {
      // Show an error message or handle incorrect PIN
      ScaffoldMessenger.of(context).showSnackBar(
        SnackBar(
          content: Text('Incorrect PIN. Please try again.'),
        ),
      );
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text('Enter PIN'),
      ),
      body: Scaffold(
        body: Center(

          child: Column(
            crossAxisAlignment: CrossAxisAlignment.center,
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              Text("Enter PIN"),
              SizedBox(
                width: 400,
                child: TextField(
                  obscureText: true,
                  keyboardType: TextInputType.number,
                  textAlign: TextAlign.center,
                  maxLength: 4,
                  onChanged: (value) {
                    setState(() {
                      enteredPin = value;
                    });
                  },
                ),
              ),
              SizedBox(height: 20),
              ElevatedButton(
                onPressed: () => _checkPinAndNavigate(context),
                child: Text('Submit'),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class SettingsPage extends StatefulWidget {
  @override
  _SettingsPageState createState() => _SettingsPageState();
}

class _SettingsPageState extends State<SettingsPage> {
  String selectedCurrency = '100';
  int upperDenomination = 100;
  int lowerDenomination = 100;
  int numberOfUpperNotes = 0;
  int numberOfLowerNotes = 0;
  int minVal = 0;
  int total = 0;

  @override
  void initState() {
    // TODO: implement initState
    super.initState();

    getSP();
  }


    Future<void> getSP() async {
      SharedPreferences prefs = await SharedPreferences.getInstance();
      setState(() {
        numberOfUpperNotes = prefs.getInt('numberOfUpperNotes') ?? 0; // Provide a default value if key is not present
        numberOfLowerNotes = prefs.getInt('numberOfLowerNotes') ?? 0; // Provide a default value if key is not present
        upperDenomination = prefs.getInt('upperDen') ?? 0; // Provide a default value if key is not present
        lowerDenomination = prefs.getInt('lowerDen') ?? 0; // Provide a default value if key is not present
        minVal = prefs.getInt('minVal') ?? 0; // Provide a default value if key is not present
        total = prefs.getInt('total') ?? 0; // Provide a default value if key is not present
      });

  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text('Settings'),
      ),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(
              'Upper Denomination',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
            DropdownButtonFormField<String>(
              value: upperDenomination==0?'100': selectedCurrency,
              onChanged: (value) {
                setState(() {

                  selectedCurrency = value!;
                  upperDenomination = int.parse(value);
                });
              },
              items: ['100', '200', '500']
                  .map((currency) => DropdownMenuItem(
                value: currency,
                child: Text(currency),
              ))
                  .toList(),
            ),
            SizedBox(height: 20),
        Text(
          'No. of Notes($numberOfUpperNotes)',
          style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
        ),
        TextFormField(
          keyboardType: TextInputType.number,
          onChanged: (value) {
            setState(() {
              numberOfUpperNotes = int.tryParse(value) ?? 0;
            });
          },
        ),
            SizedBox(height: 20),
            Text(
              'Total Upper Amount',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
            Text(
              'Total: \₹${upperDenomination * numberOfUpperNotes }',
              style: TextStyle(fontSize: 16),
            ),
            Divider(height: 50,),
            SizedBox(height: 20),
            Text(
              'Lower Denomination',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
            DropdownButtonFormField<int>(
              value: lowerDenomination==0?100: lowerDenomination,
              onChanged: (value) {
                setState(() {
                  lowerDenomination = value!;
                });
              },
              items: [100,200,500]
                  .map((denomination) => DropdownMenuItem(
                value: denomination,
                child: Text('$denomination'),
              ))
                  .toList(),
            ),
            SizedBox(height: 20),
            Text(
              'No. of Notes ($numberOfLowerNotes)',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
            TextFormField(
              keyboardType: TextInputType.number,
              onChanged: (value) {
                setState(() {
                  numberOfLowerNotes = int.tryParse(value) ?? 0;
                });
              },
              decoration: InputDecoration(
                hintText: 'Enter number of notes',
              ),
            ),
            SizedBox(height: 20),
            Text(
              'Total Lower Amount',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),

            Text(
              'Total: \₹${lowerDenomination  * numberOfLowerNotes}',
              style: TextStyle(fontSize: 16),
            ),
            SizedBox(height: 20),
            Divider(height: 50,),
            SizedBox(height: 20),
            Text(
              'Break-Off Amount',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
            TextFormField(
              keyboardType: TextInputType.number,
              onChanged: (value) {
                setState(() {
                  minVal = int.tryParse(value) ?? 0;
                });
              },
              decoration: InputDecoration(
                hintText: 'Enter Break-Off Amount',
              ),
            ),
            Text(
              'Over All Amount',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
            Text(
              'Total: \₹${total}',
              style: TextStyle(fontSize: 16),
            ),

            Center(child: ElevatedButton(onPressed: () async {

              SharedPreferences prefs = await SharedPreferences.getInstance();
              setState(() {
                total=(upperDenomination  * numberOfUpperNotes)+(lowerDenomination*numberOfLowerNotes);
                 prefs.setInt('upperDen',upperDenomination); // Provide a default value if key is not present
                 prefs.setInt('numberOfUpperNotes',numberOfUpperNotes); // Provide a default value if key is not present
                 prefs.setInt('lowerDen',lowerDenomination); // Provide a default value if key is not present
                 prefs.setInt('numberOfLowerNotes',numberOfLowerNotes); // Provide a default value if key is not present
                 prefs.setInt('minVal',minVal); // Provide a default value if key is not present
                 prefs.setInt('total',total); // Provide a default value if key is not present
              });

            }, child: Text("Set")))
          ],
        ),
      ),
    );
  }
}
