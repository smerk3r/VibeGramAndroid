package org.vibegram.messenger.storage;
import android.content.SharedPreferences; import org.vibegram.messenger.model.Account;
public final class AccountPreferences { private final SharedPreferences p; public AccountPreferences(SharedPreferences p){this.p=p;} public Account read(){return new Account(p.getString("virtual_number","VG-00000000"),p.getString("display_name","Пользователь"),p.getString("username","user"));} public void save(Account a){p.edit().putString("virtual_number",a.virtualId).putString("display_name",a.displayName).putString("username",a.username).apply();} }
