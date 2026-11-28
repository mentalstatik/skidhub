package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public abstract class ConfigCollection<T> {
  private List<T> list;

  public ConfigCollection() {
    this.list = new ArrayList();
  }

  public List<T> getList() {
    return this.list;
  }

  public void setList(ArrayList<T> list2) {
    this.list = list2;
  }
}
