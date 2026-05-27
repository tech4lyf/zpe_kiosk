bool canDispenseAmount(int amount, int upperDenomination, int lowerDenomination) {
  // Try all possible counts of upperDenomination and check if the remainder is divisible by lowerDenomination
  for (int i = 0; i <= amount ~/ upperDenomination; i++) {
    int remainingAmount = amount - (i * upperDenomination);
    if (remainingAmount % lowerDenomination == 0) {
      return true; // If the remaining amount is divisible by lowerDenomination, return true
    }
  }
  return false; // If no combination works, return false
}

