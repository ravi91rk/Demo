export function validateProfile(values) {
  const errors = {};

  // Name
  if (!values.name.trim()) errors.name = "Full name is required";

  // Phone
  if (!values.phone.trim()) {
    errors.phone = "Mobile number is required";
  } else if (!/^[6-9]\d{9}$/.test(values.phone)) {
    errors.phone = "Enter a valid 10-digit mobile number";
  }

  // Gender
  if (!values.gender) errors.gender = "Please select gender";

  // User Type
  if (!values.userType) errors.userType = "User type is required";

  // Retailer extra fields
  if (values.userType === "Retailer") {
    if (!values.businessType) errors.businessType = "Business type required";
    if (!values.shopName.trim()) errors.shopName = "Shop name required";
    if (!values.city) errors.city = "City is required";
  }

  // Address
  if (!values.address.trim()) errors.address = "Address is required";

  return errors;
}
