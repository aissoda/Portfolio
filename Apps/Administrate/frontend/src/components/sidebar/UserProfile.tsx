type UserProfileProps = {
    collapsed: boolean;
    name?: string;
    email?: string;
};

export default function UserProfile({collapsed,name = "Admin",email="admin"}:UserProfileProps){

    const initials= name
        .split(" ")
        .map((part)=> part[0])
        .join("")
        .slice(0, 2)
        .toUpperCase();

    return (
        <div className="user-profile">
            <span className="user-avatar" aria-hidden="true">
                {initials}
            </span>

            {!collapsed && (
                <span className="user-profile-details">
                    <strong>{name}</strong>
                    <small>{email}</small>
                </span>
            )}
        </div>
    )
}