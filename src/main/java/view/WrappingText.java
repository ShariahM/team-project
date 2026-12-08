package view;

import java.awt.Component;
import java.awt.Font;
import java.awt.event.HierarchyBoundsAdapter;
import java.awt.event.HierarchyEvent;
import java.util.function.Function;
import javax.swing.BorderFactory;
import javax.swing.JList;
import javax.swing.JTextArea;
import javax.swing.JViewport;
import javax.swing.ListCellRenderer;
import javax.swing.UIManager;
import javax.swing.text.DefaultCaret;

/** Read-only text that wraps onto new lines instead of running past its container's edge. */
final class WrappingText {

  private WrappingText() {
  }

  /** Returns a label-like text block in the given font that wraps long text. */
  static JTextArea create(Font font) {
    final JTextArea area = new JTextArea();
    style(area);
    area.setFont(font);
    area.setOpaque(false);
    area.setFocusable(false);
    // Keeps setText from scrolling a surrounding scroll pane to the new text.
    ((DefaultCaret) area.getCaret()).setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
    area.setForeground(UIManager.getColor("Label.foreground"));
    area.setAlignmentX(Component.LEFT_ALIGNMENT);
    return area;
  }

  /** Shows each list row with {@code textOf}, wrapped to the list's visible width. */
  static <T> void wrapRows(JList<T> list, Function<T, String> textOf) {
    wrapRows(list, textOf, value -> null);
  }

  /** Same as {@link #wrapRows(JList, Function)}, with a hover tip for each row. */
  static <T> void wrapRows(
      JList<T> list, Function<T, String> textOf, Function<T, String> toolTipOf) {
    list.setCellRenderer(new ListRenderer<>(textOf, toolTipOf));
    list.addHierarchyBoundsListener(new HierarchyBoundsAdapter() {
      @Override
      public void ancestorResized(HierarchyEvent event) {
        // Changing the fixed cell height makes the list measure its rows again.
        list.setFixedCellHeight(0);
        list.setFixedCellHeight(-1);
      }
    });
  }

  private static void style(JTextArea area) {
    area.setEditable(false);
    area.setLineWrap(true);
    area.setWrapStyleWord(true);
    area.setBorder(BorderFactory.createEmptyBorder());
  }

  /** List row renderer that wraps long rows. */
  static class ListRenderer<T> extends JTextArea implements ListCellRenderer<T> {
    private final Function<T, String> textOf;
    private final Function<T, String> toolTipOf;

    ListRenderer(Function<T, String> textOf, Function<T, String> toolTipOf) {
      this.textOf = textOf;
      this.toolTipOf = toolTipOf;
      style(this);
      setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
    }

    @Override
    public Component getListCellRendererComponent(
        JList<? extends T> list, T value, int index, boolean isSelected, boolean cellHasFocus) {
      setText(textOf.apply(value));
      setToolTipText(toolTipOf.apply(value));
      setFont(list.getFont());
      setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
      setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
      final int width =
          list.getParent() instanceof JViewport ? list.getParent().getWidth() : list.getWidth();
      setSize(width > 0 ? width : Short.MAX_VALUE, Short.MAX_VALUE);
      return this;
    }
  }
}
