package water.client.internal;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.UUID;

public interface Account {
  String name();

  String type();

  void write(DataOutput dataOutput) throws IOException;

  UUID uuid();

  UUID skin();

  boolean canLogin();

  void login(AccountLoginListener accountLoginListener);

  boolean insecure();

  String typeTipKey();

  static void writeUTF(DataOutput dataOutput, Account account) throws IOException {
    String text = account.type();
    dataOutput.writeUTF(text);
    account.write(dataOutput);
  }

  static Account readUTF(DataInput dataInput) throws IOException {
    dataInput.readUTF();
    String utf = dataInput.readUTF();
    return new OfflineAccount(utf);
  }
}
