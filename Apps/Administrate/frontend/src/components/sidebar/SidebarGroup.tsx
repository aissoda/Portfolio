import SidebarItem from "./SidebarItem.tsx";
import type { SidebarSection } from "./sidebar.types.ts";

type SidebarGroupProps = ({
    section: SidebarSection;
    collapsed: boolean;
    currentPath: string;
});

export default function SidebarGroup({section,collapsed,currentPath}: SidebarGroupProps){
    return(
      <section className="sidebar-group">
          {section.label && (
              <h2
                  className="sidebar-group-title"
                  aria-label={section.label}
              >
                  {collapsed ? section.shortLabel ?? section.label : section.label}
              </h2>
          )}

          <ul className="sidebar-list">
              {section.items.map((item) => (
                  <SidebarItem key={item.href} item={item} collapsed={collapsed} currentPath={currentPath}/>
              ))}
          </ul>
      </section>
    );
}
