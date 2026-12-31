function calculateDiscountedPrice(price, discountPercent) {
  console.log("[DEBUG] Input price:", price, "discountPercent:", discountPercent);

  const discountAmount = (price * discountPercent) / 100;
  console.log("[DEBUG] Calculated discountAmount:", discountAmount);

  const finalPrice = price - discountAmount;
  console.log("[DEBUG] Final price:", finalPrice);

  return finalPrice;
}

const total = calculateDiscountedPrice(500, 15);
console.log("Returned total:", total);
