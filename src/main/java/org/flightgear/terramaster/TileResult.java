/*
 * terramaster a application to download Flightgear scenery.
 * Copyright (C) 2018  Keith Paterson (Portree Kid)
 * 
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 2 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.flightgear.terramaster;

public class TileResult {

  private String url;
  private Exception e;
  public int actualDownloads;
  public int equal;
  public long numberBytes;
  public long time;
  public int errors;

  public TileResult(String url) {
    this.url = url;
  }

  public String getUrl() {
    return url;
  }

  public Exception getException() {
    return e;
  }

  public void setException(Exception e) {
    this.e = e;
  }

}
