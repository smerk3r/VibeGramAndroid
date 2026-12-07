const { onCall, HttpsError } = require("firebase-functions/v2/https");
const { initializeApp } = require("firebase-admin/app");
const { getAuth } = require("firebase-admin/auth");

initializeApp();

// The owner role is granted only after the account verifies this exact email.
// Never grant owner privileges from client-side email checks.
const OWNER_EMAIL = "smerk3r@gmail.com";

exports.claimOwner = onCall(async (request) => {
  if (!request.auth) {
    throw new HttpsError("unauthenticated", "Сначала войдите в аккаунт.");
  }
  const user = await getAuth().getUser(request.auth.uid);
  if (!user.email || user.email.toLowerCase() !== OWNER_EMAIL ||
      user.emailVerified !== true) {
    throw new HttpsError("permission-denied", "Этот аккаунт не является владельцем.");
  }
  await getAuth().setCustomUserClaims(user.uid, { owner: true });
  return { ok: true };
});
